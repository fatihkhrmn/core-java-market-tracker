# Core Java Real-Time Market Tracker

An asynchronous, multi-threaded financial market tracker built entirely with **Core Java**. This project demonstrates a deep understanding of robust software engineering principles without relying on heavy frameworks like Spring Boot. It dynamically fetches real-time prices for Cryptocurrencies, Commodities, and Stocks from live external APIs (Binance and Yahoo Finance).

## 🚀 Key Features

* **Asynchronous Data Fetching:** Utilizes `ExecutorService` thread pools to fetch multiple asset prices concurrently, drastically reducing execution time.
* **Thread-Safe Architecture:** Implements `ConcurrentHashMap` to prevent race conditions and ensure data integrity across multiple threads.
* **Dynamic API Routing (Strategy Pattern):** Easily extendable architecture that routes assets to their respective API clients (e.g., Crypto to Binance, Stocks to Yahoo) without modifying core business logic.
* **Real-Time Data Parsing:** Uses the native Java 11+ `HttpClient` for network calls and custom String manipulation algorithms to parse JSON responses without third-party libraries (like Jackson or Gson).
* **Data Analysis:** Leverages the **Java Stream API** for declarative, functional-style data filtering and aggregations (e.g., finding the highest-priced asset).

## 🛠️ Architecture & Technologies

* **Language:** Java 17 (Core Java)
* **Networking:** `java.net.http.HttpClient`
* **Concurrency:** `ExecutorService`, `Executors`, `ConcurrentHashMap`
* **Data Processing:** Java Stream API, Lambdas, Method References
* **Design Patterns:** Strategy Pattern, Dependency Injection (Constructor Injection)
* **External APIs:**
    * [Binance API](https://binance-docs.github.io/apidocs/) (Cryptocurrencies)
    * [Yahoo Finance API](https://financeapi.net/) (Commodities, Equities)

## 🏗️ Core Components

1. **`FinancialAsset` (Model):** Encapsulated data model representing a tradable asset.
2. **`PriceFetcher` (Interface):** The contract for fetching prices, allowing flexible integration of multiple data sources.
3. **`BinancePriceService` & `YahooPriceService` (Implementations):** Concrete classes handling API-specific HTTP requests, User-Agent spoofing, and JSON string parsing.
4. **`MarketTracker` (Core Engine):** The central registry and execution engine that manages the thread-safe asset pool, routes fetchers via the Strategy pattern, and handles multi-threaded execution.

## 🏃‍♂️ How to Run

1. Clone the repository:
   ```bash
   git clone [https://github.com/your-username/your-repo-name.git](https://github.com/your-username/your-repo-name.git)