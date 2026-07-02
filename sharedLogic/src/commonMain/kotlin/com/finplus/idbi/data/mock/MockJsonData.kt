package com.finplus.idbi.data.mock

object MockJsonData {
    val HEALTH_JSON = """
    {
      "score": 82,
      "rating": "Excellent",
      "savingsRate": 24.5,
      "debtToIncomeRatio": 12.0,
      "scoreBreakdown": [
        {
          "title": "Savings Consistency",
          "scoreImpact": 15,
          "isPositive": true,
          "description": "Saved >20% of income consistently for 6 months."
        },
        {
          "title": "Debt-to-Income",
          "scoreImpact": 20,
          "isPositive": true,
          "description": "Debt payments are less than 15% of your monthly income."
        },
        {
          "title": "Emergency Fund Buffer",
          "scoreImpact": 10,
          "isPositive": true,
          "description": "Emergency fund covers 4.5 months of expenses."
        },
        {
          "title": "Credit Utilization",
          "scoreImpact": -5,
          "isPositive": false,
          "description": "Credit card usage was slightly high at 38% last month."
        }
      ],
      "recommendations": [
        "Create automatic sweeps to your Emergency Fund to maximize interest.",
        "Keep credit card utilization below 30% to gain an extra 5 points.",
        "Consider pre-paying high interest loans early if buffer permits."
      ]
    }
    """.trimIndent()

    val TRANSACTIONS_JSON = """
    [
      {
        "id": "t1",
        "title": "HDFC Salary Credit",
        "category": "Salary",
        "amount": 95000.00,
        "date": "2026-06-30",
        "type": "INCOME"
      },
      {
        "id": "t2",
        "title": "Dmart Shopping",
        "category": "Groceries",
        "amount": 4200.00,
        "date": "2026-07-01",
        "type": "EXPENSE"
      },
      {
        "id": "t3",
        "title": "Shell Petrol Pump",
        "category": "Fuel",
        "amount": 2500.00,
        "date": "2026-07-02",
        "type": "EXPENSE"
      },
      {
        "id": "t4",
        "title": "Netflix Subscription",
        "category": "Entertainment",
        "amount": 649.00,
        "date": "2026-07-02",
        "type": "EXPENSE"
      },
      {
        "id": "t5",
        "title": "Swiggy Food Delivery",
        "category": "Food",
        "amount": 1280.00,
        "date": "2026-07-02",
        "type": "EXPENSE"
      },
      {
        "id": "t6",
        "title": "Rent Payment",
        "category": "Rent",
        "amount": 18000.00,
        "date": "2026-07-01",
        "type": "EXPENSE"
      },
      {
        "id": "t7",
        "title": "Zerodha Dividend",
        "category": "Investment",
        "amount": 1500.00,
        "date": "2026-06-28",
        "type": "INCOME"
      }
    ]
    """.trimIndent()

    val SAVINGS_GOALS_JSON = """
    [
      {
        "id": "g1",
        "title": "New Car Fund",
        "category": "Car",
        "targetAmount": 300000.00,
        "currentAmount": 180000.00,
        "targetDate": "Dec 2025",
        "iconName": "Car"
      },
      {
        "id": "g2",
        "title": "Emergency Fund",
        "category": "Emergency",
        "targetAmount": 150000.00,
        "currentAmount": 120000.00,
        "targetDate": "Aug 2025",
        "iconName": "Emergency"
      },
      {
        "id": "g3",
        "title": "Europe Trip 2026",
        "category": "Vacation",
        "targetAmount": 250000.00,
        "currentAmount": 50000.00,
        "targetDate": "May 2026",
        "iconName": "Vacation"
      }
    ]
    """.trimIndent()
}
