package org.ldv.sushi_api.dao

import org.ldv.sushi_api.model.entity.AlimentBox
import org.springframework.data.jpa.repository.JpaRepository

interface AlimentBoxDao :  JpaRepository<AlimentBox,AlimentBoxId> {
}