package io.github.riadhmnasri.cleanarchitectureorder.entities

class EmptyOrderError : IllegalArgumentException("An order must contain at least one line")

class NegativeAmountError : IllegalArgumentException("A monetary amount cannot be negative")

class CurrencyMismatchError : IllegalArgumentException("Cannot combine amounts in different currencies")
