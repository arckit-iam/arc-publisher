// SPDX-FileCopyrightText: 2026 Dédale Solutions
// SPDX-License-Identifier: EUPL-1.2

package arckit.arcpublisher.infrastructure.config;

import arckit.arcpublisher.domain.port.OrderRepository;
import arckit.arcpublisher.domain.port.ProvisioningEventPort;
import arckit.arcpublisher.domain.service.OrderSchedulerService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

@Configuration
@EnableScheduling
public class DomainConfig {

    @Bean
    public OrderSchedulerService orderSchedulerService(OrderRepository orderRepository,
                                                    ProvisioningEventPort provisioningEventPort) {
        return new OrderSchedulerService(orderRepository, provisioningEventPort);
    }
}
