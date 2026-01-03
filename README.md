
# Duplicate Payment Detection System

## Overview

The Duplicate Payment Detection System is a Java-based backend application designed to detect and block duplicate payment transactions. It simulates real-world banking and fintech payment workflows where duplicate debits may occur due to retries, network failures, or repeated user actions.

The system ensures transaction integrity and idempotency using deterministic, rule-based validation and time-window analysis.

---

## Problem Statement

In digital payment systems, duplicate transactions can occur due to:

* Network retries
* User double-clicking payment actions
* Payment gateway resends
* Backend timeouts

If not handled properly, these duplicates may cause:

* Multiple debits for the same payment
* Financial loss
* Customer dissatisfaction
* Compliance and audit issues

This project provides a backend solution to prevent such duplicate payments.

---

## Solution

Each transaction is validated against previously processed transactions using the following rules:

* Same user
* Same amount
* Same merchant
* Occurring within a configurable time window

If all conditions are satisfied, the transaction is flagged and blocked as a duplicate.

---

## Features

* Rule-based duplicate transaction detection
* Configurable time window via external configuration
* Batch transaction processing using CSV input
* Generation of multiple CSV output reports
* Summary report for reconciliation and auditing
* Clean object-oriented Java design
* Easy to explain and interview-friendly logic

---

## System Architecture

```
transactions.csv
        ↓
CSV Transaction Reader
        ↓
Duplicate Detection Logic
        ↓
Payment Processor
        ↓
CSV Output Reports + Summary
```

---

## Project Structure

```
DuplicatePaymentDetection/
├── src/
│   ├── Transaction.java
│   ├── DuplicateChecker.java
│   ├── CsvTransactionReader.java
│   ├── CsvResultWriter.java
│   ├── SummaryCsvWriter.java
│   ├── ConfigLoader.java
│   ├── PaymentProcessor.java
│   └── Main.java
├── transactions.csv
├── config.properties
├── output_results.csv
├── duplicate_transactions.csv
└── summary_report.csv
```

---

## Input Format

The system reads payment data from a CSV file named `transactions.csv`.

### CSV Columns

* `transaction_id` – Unique transaction identifier
* `user_id` – Customer ID
* `amount` – Transaction amount
* `merchant` – Merchant name
* `timestamp` – Transaction time (ISO-8601 format)

### Sample Input

```csv
transaction_id,user_id,amount,merchant,timestamp
TXN1001,USER1,5000,Amazon,2025-01-01T10:00:00
TXN1002,USER1,5000,Amazon,2025-01-01T10:00:30
```

---

## Output Reports

### output_results.csv

Contains all transactions with their final processing status.

```csv
transaction_id,user_id,amount,merchant,timestamp,status
TXN1001,USER1,5000,Amazon,2025-01-01T10:00:00,PROCESSED_SUCCESSFULLY
TXN1002,USER1,5000,Amazon,2025-01-01T10:00:30,DUPLICATE_BLOCKED
```

---

## Technology Stack

* Java
* Object-Oriented Programming (OOP)
* CSV File Processing
* Time-based validation using LocalDateTime
* In-memory data storage

---

