# Market Assistant Project

Link to the Presentations
https://drive.google.com/file/d/1jE09hGjEA4DP03OB3bWXWtImuOlnWkD5/view?usp=drive_link

The Mini Market Terminal is a Java command-line application that reads historical stock prices from CSV files in `Datasets/`.

For this project, all group members were responsible for various methods in the Price class. In the main class, Matt and Aidan worked to extract data from the Market data_2025.zip file. As for the rest of the code in Main, each member worked to create a fully functional terminal for users. On top of this, Aidan was responsible for implementing most of the code that catches invalid inputs and returning error messages. As for the AI integration into this project, Matt would create the AiStockAnalyst and pom.xml class, while Aidan would create the AiStockComparator class and ensured the ai was implemented properly.

## UML Class Diagram
<img width="1536" height="816" alt="Market Assistant UML Class Diagram" src="https://github.com/user-attachments/assets/1eb625c2-3a0b-4eb7-94fd-0b46ed66e7d3" />


## Run

From the project root, set your OpenAI API key and launch the application with Maven:

```bash
export OPENAI_API_KEY="your-api-key"
mvn compile exec:java
```

Menu option 10 (AI Stock Analyst) calculates stock statistics in Java and asks the OpenAI API to explain them. Option 11 (AI Stock Comparison) calculates statistics for multiple stocks in Java, then asks the AI to compare them. Both AI options require an internet connection and a valid `OPENAI_API_KEY`. The other menu options work with the local CSV data.

The menu offers:

1. Analyze a stock's latest prices, period high/low closes, and best/worst trading days.
2. Compare two stocks' latest available records.
3. Browse the tickers discovered from the dataset files.
4. View a summary of latest daily stock movements.
5. View a stock's market history.
6. Filter a stock's history by date range and sort by date, closing price, or volume..
7. Compare at least two stocks over a selected date range. The comparison includes period return, average closing price, highest high, lowest low, and average volume.
8. View the watchlist with each ticker's latest available local price and daily change.
9. Add a stock to or remove a stock from the watchlist.
10. AI Stock Analyst.
11. AI Stock Comparison.
12. Exit.

The watchlist is kept for the current application run. Date inputs use `YYYY-MM-DD` and include both the start and end dates.

Dataset filenames must use the format `TICKER_2025.csv`, with a header row followed by `Date,Open,High,Low,Close,Volume` values. For example, `Datasets/AAPL_2025.csv` is available as ticker `AAPL`.


