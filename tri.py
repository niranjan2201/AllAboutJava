import matplotlib.pyplot as plt
import numpy as np

# Sample data
days = np.arange(1, 11)   # 10 days
stock_prices = [100, 102, 98, 105, 110, 108, 115, 120, 118, 125]

plt.plot(days, stock_prices, marker='o', linestyle='-', color='b')
plt.title("Stock Prices Over Time")
plt.xlabel("Day")
plt.ylabel("Stock Price")
plt.grid(True)
plt.show()

# Sample age data
ages = [22, 25, 30, 35, 40, 28, 26, 30, 45, 50, 60, 22, 25, 30, 28]

plt.hist(ages, bins=6, color='skyblue', edgecolor='black')
plt.title("Age Distribution")
plt.xlabel("Age")
plt.ylabel("Frequency")
plt.show()

# Categories and values
categories = ['A', 'B', 'C', 'D']
values = [23, 17, 35, 29]

plt.bar(categories, values, color=['red', 'green', 'blue', 'orange'])
plt.title("Categorical Comparison")
plt.xlabel("Category")
plt.ylabel("Values")
plt.show()

# Example: Hours studied vs Exam scores
hours_studied = [2, 3, 4, 5, 6, 7, 8, 9]
exam_scores = [50, 55, 60, 65, 70, 75, 80, 90]

plt.scatter(hours_studied, exam_scores, color='purple', marker='o')
plt.title("Hours Studied vs Exam Scores")
plt.xlabel("Hours Studied")
plt.ylabel("Exam Score")
plt.grid(True)
plt.show()
