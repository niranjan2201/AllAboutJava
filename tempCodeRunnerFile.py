days = np.arange(1, 11)   # 10 days
stock_prices = [100, 102, 98, 105, 110, 108, 115, 120, 118, 125]

plt.plot(days, stock_prices, marker='o', linestyle='-', color='b')
plt.title("Stock Prices Over Time")
plt.xlabel("Day")
plt.ylabel("Stock Price")
plt.grid(True)
plt.show()