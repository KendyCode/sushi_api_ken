package org.ldv.sushi_api.dao

import org.ldv.sushiapi.model.entity.Box
import org.springframework.data.jpa.repository.JpaRepository

interface BoxDao : JpaRepository<Box, Long> {
}