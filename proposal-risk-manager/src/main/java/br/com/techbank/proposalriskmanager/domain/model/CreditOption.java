package br.com.techbank.proposalriskmanager.domain.model;

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "credit_options")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditOption extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "provider_name", nullable = false)
    public String providerName;

    @Column(name = "interest_rate", nullable = false)
    public BigDecimal interestRate;

    @Column(nullable = false)
    public Integer installments;

    @ManyToOne
    @JoinColumn(name = "proposal_id", nullable = false)
    public Proposal proposal;

    @Column(name = "total_amount", precision = 15, scale = 2)
    private BigDecimal totalAmount;
}