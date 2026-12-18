package com.jihadjpbd.kajkothay.backend.exception

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

open class KajKothayApiException(
    override val message: String,
    val status: HttpStatus = HttpStatus.BAD_REQUEST
) : RuntimeException(message)

@ResponseStatus(HttpStatus.NOT_FOUND)
class ResourceNotFoundException(
    resourceName: String,
    fieldName: String,
    fieldValue: Any
) : KajKothayApiException("$resourceName not found with $fieldName: '$fieldValue'", HttpStatus.NOT_FOUND)

@ResponseStatus(HttpStatus.UNAUTHORIZED)
class UnauthorizedException(
    message: String = "Unauthorized access"
) : KajKothayApiException(message, HttpStatus.UNAUTHORIZED)
