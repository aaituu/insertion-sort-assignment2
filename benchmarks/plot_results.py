#!/usr/bin/env python3
import pandas as pd
import matplotlib.pyplot as plt
import numpy as np
import sys
import os

def plot_performance(csv_file):
    """Generate performance plots from benchmark results"""
    
    # Read data
    df = pd.read_csv(csv_file)
    
    # Create output directory
    os.makedirs('docs/performance-plots', exist_ok=True)
    
    input_types = df['InputType'].unique()
    
    # 1. Time vs Input Size (all input types)
    plt.figure(figsize=(12, 7))
    for input_type in input_types:
        data = df[df['InputType'] == input_type]
        plt.plot(data['InputSize'], data['TimeMillis'], 
                marker='o', label=input_type, linewidth=2)
    
    plt.xlabel('Input Size (n)', fontsize=12)
    plt.ylabel('Execution Time (ms)', fontsize=12)
    plt.title('Insertion Sort: Execution Time vs Input Size', fontsize=14, fontweight='bold')
    plt.legend()
    plt.grid(True, alpha=0.3)
    plt.xscale('log')
    plt.yscale('log')
    plt.tight_layout()
    plt.savefig('docs/performance-plots/time_vs_size.png', dpi=300)
    print("✓ Saved: docs/performance-plots/time_vs_size.png")
    
    # 2. Comparisons vs Input Size
    plt.figure(figsize=(12, 7))
    for input_type in input_types:
        data = df[df['InputType'] == input_type]
        plt.plot(data['InputSize'], data['Comparisons'], 
                marker='s', label=input_type, linewidth=2)
    
    # Add theoretical O(n²) line

    sizes = [n for n in df['InputSize'].unique() if str(n).isdigit()]
    sizes_int = sorted([int(n) for n in sizes])

    theoretical = [n**2 for n in sizes_int]
    plt.plot(sizes_int, theoretical, 'k--', label='O(n²) theoretical', alpha=0.5)
    
    plt.xlabel('Input Size (n)', fontsize=12)
    plt.ylabel('Number of Comparisons', fontsize=12)
    plt.title('Insertion Sort: Comparisons vs Input Size', fontsize=14, fontweight='bold')
    plt.legend()
    plt.grid(True, alpha=0.3)
    plt.xscale('log')
    plt.yscale('log')
    plt.tight_layout()
    plt.savefig('docs/performance-plots/comparisons_vs_size.png', dpi=300)
    print("✓ Saved: docs/performance-plots/comparisons_vs_size.png")
    
    # 3. Swaps vs Input Size
    plt.figure(figsize=(12, 7))
    for input_type in input_types:
        data = df[df['InputType'] == input_type]
        plt.plot(data['InputSize'], data['Swaps'], 
                marker='^', label=input_type, linewidth=2)
    
    plt.xlabel('Input Size (n)', fontsize=12)
    plt.ylabel('Number of Swaps', fontsize=12)
    plt.title('Insertion Sort: Swaps vs Input Size', fontsize=14, fontweight='bold')
    plt.legend()
    plt.grid(True, alpha=0.3)
    plt.xscale('log')
    plt.yscale('log')
    plt.tight_layout()
    plt.savefig('docs/performance-plots/swaps_vs_size.png', dpi=300)
    print("✓ Saved: docs/performance-plots/swaps_vs_size.png")
    
        # 4. Bar chart comparing input types at largest size
    plt.figure(figsize=(10, 6))
    largest_size = df['InputSize'].max()

    # сгруппируем, чтобы каждая категория была одна
    data_largest = (
        df[df['InputSize'] == largest_size]
        .groupby('InputType', as_index=False)
        .mean(numeric_only=True)
    )

    x = np.arange(len(data_largest))
    width = 0.25

    plt.bar(x - width, data_largest['Comparisons'].values / 1e6,
            width, label='Comparisons (M)', alpha=0.8)
    plt.bar(x, data_largest['Swaps'].values / 1e6,
            width, label='Swaps (M)', alpha=0.8)
    plt.bar(x + width, data_largest['TimeMillis'].values,
            width, label='Time (ms)', alpha=0.8)

    plt.xlabel('Input Type', fontsize=12)
    plt.ylabel('Metrics (normalized)', fontsize=12)
    plt.title(f'Insertion Sort Performance Comparison (n={largest_size})',
              fontsize=14, fontweight='bold')
    plt.xticks(x, data_largest['InputType'], rotation=15)
    plt.legend()
    plt.grid(True, alpha=0.3, axis='y')
    plt.tight_layout()
    plt.savefig('./docs/performance-plots/comparison_bar_chart.png', dpi=300)
    print("✓ Saved: docs/performance-plots/comparison_bar_chart.png")


if __name__ == '__main__':
    csv_file = 'results/insertion_sort_results.csv'
    if not os.path.exists(csv_file):
        print(f"❌ Error: {csv_file} not found!")
        print("   Run benchmarks first: mvn exec:java -Dexec.mainClass='cli.BenchmarkRunner'")
        sys.exit(1)
    
    plot_performance(csv_file)
