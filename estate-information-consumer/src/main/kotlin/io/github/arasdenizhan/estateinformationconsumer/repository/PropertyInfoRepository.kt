package io.github.arasdenizhan.estateinformationconsumer.repository

import io.github.arasdenizhan.estateinformationconsumer.model.entity.PropertyInfo
import org.springframework.data.jpa.repository.JpaRepository

interface PropertyInfoRepository : JpaRepository<PropertyInfo, Long>