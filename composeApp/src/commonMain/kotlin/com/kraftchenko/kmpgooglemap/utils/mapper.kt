package com.kraftchenko.kmpgooglemap.utils

import com.kraftchenko.kmpgooglemap.data.local.database.entities.CoordinateEntity
import com.kraftchenko.kmpgooglemap.domain.model.Coordinate

fun CoordinateEntity.toDomain() = Coordinate(
    id = id,
    latitude = latitude,
    longitude = longitude,
    title = title,
    description = description
)

fun Coordinate.toEntity() = CoordinateEntity(
    id = id,
    latitude = latitude,
    longitude = longitude,
    title = title,
    description = description
)