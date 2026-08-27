# Tip Calculator – Android App

A simple and user-friendly Android application for calculating tips and splitting restaurant or service bills quickly and accurately.

## ✨ Features

- Enter and validate the bill amount
- Quick tip selection: **10%, 15%, and 20%**
- Custom tip percentage using an interactive slider
- Split the bill between multiple people
- Round up the total bill
- Instantly calculate:
  - Tip amount
  - Total bill amount
  - Amount payable per person
- Input validation for empty or invalid bill amounts
- Toast notification after a successful calculation

## 🛠️ Technologies Used

- **Kotlin**
- **Android SDK**
- **XML**
- **Material Components**
- **AndroidX**
- **Android Studio**

## 📸 Screenshots

### 1. Initial Screen

The app opens with the default 15% tip selection, one person, and empty calculation results.

![Initial Screen](screenshots/01-initial-screen.png)

### 2. Filled Input

A bill amount has been entered and the bill is configured to be split between three people.

![Filled Input](screenshots/02-filled-input.png)

### 3. Before Calculation

A bill amount of ₹6999 is entered with one person selected, but the calculation has not yet been performed.

![Before Calculation](screenshots/03-before-calculation.png)

### 4. After Calculation

After pressing **Calculate**, the app displays the tip amount, total bill, and per-person amount, along with a confirmation notification.

![After Calculation](screenshots/04-after-calculation.png)

## 📂 Project Files

```text
Tip-Calculator-Android/
├── MainActivity.kt
├── activity_main.xml
├── colors.xml
└── screenshots/
    ├── 01-initial-screen.png
    ├── 02-filled-input.png
    ├── 03-before-calculation.png
    └── 04-after-calculation.png
```

## 🚀 How It Works

1. Enter the bill amount.
2. Select a tip percentage using a preset button or the slider.
3. Choose how many people will split the bill.
4. Optionally enable **Round up total**.
5. Press **Calculate**.
6. The app displays the tip, total bill, and per-person amount.

## 📌 Main Calculation

The application calculates the tip using the selected percentage and adds it to the original bill. If bill splitting is enabled, the final total is divided by the selected number of people.

## 👩‍💻 Project

**Project:** Tip Calculator – Android App
