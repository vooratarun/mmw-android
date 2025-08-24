package com.makemywin.app.preview

import com.makemywin.app.models.CashInfo
import com.makemywin.app.models.WalletDetailsResponse
import com.makemywin.app.models.WithdrawResponse

val sampleWalletResponse = WalletDetailsResponse(
    winnings = CashInfo(100),
    totalBalance = CashInfo(100),
    lifetimeWinnings = CashInfo(100),
    bonus = CashInfo(100),
    deposit = CashInfo(100),
    gamesPlayed = 10
)

val sampleWithdrawResponse = WithdrawResponse(
    canWithdraw = true,
    winnings = CashInfo(100),
    deductPercentage = 5f,
    isUpiVerified = false,
    maxAmount = CashInfo(200),
    minAmount = CashInfo(10),
    userVpa = "9717263330@paytm",
    withdrawMessage = "Min ₹10 - Max ₹100 once per day",
    withdrawHighlightMessage = "First withdrawal - 100 INR max"
)

val sampleWithdrawResponseWithNoHighlight = WithdrawResponse(
    canWithdraw = true,
    winnings = CashInfo(100),
    deductPercentage = 5f,
    isUpiVerified = false,
    maxAmount = CashInfo(200),
    minAmount = CashInfo(10),
    userVpa = "9717263330@paytm",
    withdrawMessage = "Min ₹10 - Max ₹100 once per day",
    withdrawHighlightMessage = ""
)

