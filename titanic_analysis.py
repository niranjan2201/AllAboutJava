import pandas as pd
import numpy as np

# 1. Load and understand data
df = pd.read_csv('https://raw.githubusercontent.com/datasciencedojo/datasets/master/titanic.csv')

print("Dataset Shape:", df.shape)
print("\nData Types:")
print(df.dtypes)
print("\nFirst 5 rows:")
print(df.head())

# 2. Data type classification
print("\n=== DATA TYPE CLASSIFICATION ===")

# Structural classification
categorical = ['Name', 'Sex', 'Ticket', 'Cabin', 'Embarked']
numerical = ['PassengerId', 'Survived', 'Pclass', 'Age', 'SibSp', 'Parch', 'Fare']

print("Categorical:", categorical)
print("Numerical:", numerical)

# Measurement scale classification
nominal = ['Name', 'Sex', 'Ticket', 'Cabin', 'Embarked']
ordinal = ['Pclass', 'Survived']
interval_ratio = ['Age', 'SibSp', 'Parch', 'Fare', 'PassengerId']

print("\nNominal:", nominal)
print("Ordinal:", ordinal)
print("Interval/Ratio:", interval_ratio)

# 3. Data cleaning and preprocessing
print("\n=== DATA CLEANING ===")
print("Missing values:")
print(df.isnull().sum())

# Handle missing values
df['Age'].fillna(df['Age'].median(), inplace=True)
df['Embarked'].fillna(df['Embarked'].mode()[0], inplace=True)
df.drop('Cabin', axis=1, inplace=True)

print("\nAfter cleaning:")
print(df.isnull().sum())

print("\nCleaned dataset shape:", df.shape)