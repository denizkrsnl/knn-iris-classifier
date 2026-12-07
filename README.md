# KNN Iris Classifier

A simple K-Nearest Neighbors (KNN) classifier that I developed in Java as a university project.

The program classifies Iris flowers using their features without any external machine learning libraries.

## Features

- KNN algorithm implemented from scratch
- Euclidean distance calculation
- Majority voting
- Custom K value
- Accuracy calculation
- Classification of user input

## Dataset

- 105 training samples
- 45 test samples
- 3 different Iris species

## Results

| K Value | Accuracy |
|---------|----------|
| 1 | 100% |
| 3 | 100% |
| 5 | 100% |
| 7 | 97.78% |
| 9 | 97.78% |

## How to Run

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Set the following program arguments:

   `3 iris.data iris.test.data`

4. Run Main.java.

The first argument is the K value, which can be changed.

## About

I developed this project to understand how the KNN algorithm works and improve my knowledge of machine learning.
