package com.recreo.bootstrap;

import com.recreo.adapters.content.CatalogueYaml;
import com.recreo.application.Catalogue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
class ContenuConfiguration {

    @Bean
    Catalogue catalogue() {
        return new CatalogueYaml("");
    }
}
