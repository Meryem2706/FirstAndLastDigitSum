# First & Last Digit Sum Calculator

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Topic](https://img.shields.io/badge/Topic-Number%20Theory-0969DA?style=for-the-badge)

A **Java** utility that extracts and sums the first and last digits of any multi-digit integer without string conversion.

## Overview
- **Pure Arithmetic Extraction:** Isolates boundary digits using modulo (`% 10`) and integer division (`/ 10`) in $O(\log_{10} n)$ time.
- **Input & Sign Validation:** Supports negative integers via `Math.abs()` and rejects single-digit inputs.

## Run Locally
    javac FirstAndLastDigitSum.java
    java FirstAndLastDigitSum
