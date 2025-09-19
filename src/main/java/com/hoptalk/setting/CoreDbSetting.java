package com.hoptalk.setting;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author Saugat Thapaliya
 */
@Component("coreDbSetting")
@ConfigurationProperties("datasource.core")
public class CoreDbSetting extends AbstractDbSetting {
}
