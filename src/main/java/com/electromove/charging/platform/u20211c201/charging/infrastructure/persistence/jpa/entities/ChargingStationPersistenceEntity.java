package com.electromove.charging.platform.u20211c201.charging.infrastructure.persistence.jpa.entities;

import com.electromove.charging.platform.u20211c201.shared.domain.model.valueobjects.EnergyUnit;
import com.electromove.charging.platform.u20211c201.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * JPA persistence entity for charging stations.
 *
 * <p>The station status is not stored because it is calculated by the aggregate. The {@code version}
 * column implements optimistic locking. The audit columns {@code created_at} and {@code updated_at} are
 * inherited from {@link AuditableAbstractPersistenceEntity}.</p>
 *
 * @author Palacin Lazo Gerardo Valentin
 */
@Entity
@Table(name = "charging_stations")
@Getter
@Setter
@NoArgsConstructor
public class ChargingStationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Column(name = "station_code", nullable = false, unique = true, length = 9)
    private String stationCode;

    @Column(name = "location_code", nullable = false)
    private String locationCode;

    @Column(name = "available_energy_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal availableEnergyAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "available_energy_unit", nullable = false, length = 3)
    private EnergyUnit availableEnergyUnit;

    @Column(name = "active_session_id")
    private Long activeSessionId;
}
