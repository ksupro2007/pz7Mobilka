package com.example.pz7_gibadullin_pr25107.domain.exception


open class DomainException(message: String) : Exception(message)


class ValidationException(message: String) : DomainException(message)


class UnauthorizedException(message: String = "Пользователь не авторизован") : DomainException(message)
