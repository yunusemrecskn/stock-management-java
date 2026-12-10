<div align="center">

# 📦 Stock Management System

**Java Swing + MySQL inventory app: sign-up/login, add & check stock, product sales, generic data helpers.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white) ![Java Swing](https://img.shields.io/badge/Java%20Swing-5382A1?style=for-the-badge) ![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white) ![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white) ![Programming II](https://img.shields.io/badge/Programming%20II-8250df?style=for-the-badge) ![2022](https://img.shields.io/badge/2022-2ea44f?style=for-the-badge)

</div>

---

## 📖 Overview

A desktop inventory application. Users sign up and log in, add products to stock, browse and filter the stock table and record sales; data is stored in MySQL through JDBC.

## ✨ Features

- Login / sign-up screens
- Add stock, check stock (JTable), selling screen
- JDBC data layer (`DB.java`) and a generic helper class
- Sample data files (`Users.csv`, `IncomeExpenseTable.csv`)

## 🚀 Getting Started

```bash
# needs MySQL Connector/J and the KGradientPanel (keeptoo) Swing library on the classpath
# create a MySQL database and set the credentials in src/main/java/bp2project/DB.java
mvn compile exec:java -Dexec.mainClass=bp2project.BP2Project
```

## 📁 Project Structure

```text
stock-management-java/
├── lib/
│   └── unknown/
├── src/
│   ├── main/
│   └── test/
├── IncomeExpenseTable.csv
├── pom.xml
├── Proje Rapor Taslak.docx
└── Users.csv
```

## 🎓 Context

Term project — Programming II (Java), Fatih Sultan Mehmet Vakıf University, spring 2022.

---

<div align="center">

Made by **[Yunus Emre Coşkun](https://github.com/yunusemrecskn)** · Computer Engineering @ Fatih Sultan Mehmet Vakıf University

</div>
