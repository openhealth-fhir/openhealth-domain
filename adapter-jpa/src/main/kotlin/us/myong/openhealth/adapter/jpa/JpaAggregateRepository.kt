package us.myong.openhealth.adapter.jpa

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.repository.NoRepositoryBean

@NoRepositoryBean
public interface JpaAggregateRepository<E : AggregateEntity> : JpaRepository<E, String>
