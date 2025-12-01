package org.ldv.sushi_api.dao

import org.ldv.sushiapi.model.entity.Saveur
import org.springframework.data.jpa.repository.JpaRepository

interface SaveurDao : JpaRepository<Saveur, Long> {
}