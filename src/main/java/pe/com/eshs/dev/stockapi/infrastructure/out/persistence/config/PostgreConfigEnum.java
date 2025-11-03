package pe.com.eshs.dev.stockapi.infrastructure.out.persistence.config;

import io.r2dbc.postgresql.PostgresqlConnectionConfiguration;
import io.r2dbc.postgresql.PostgresqlConnectionFactory;
import io.r2dbc.postgresql.codec.EnumCodec;
import io.r2dbc.spi.ConnectionFactories;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.ConnectionFactoryOptions;
import io.r2dbc.spi.Option;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.r2dbc.ConnectionFactoryOptionsBuilderCustomizer;
import org.springframework.boot.autoconfigure.r2dbc.R2dbcProperties;
import org.springframework.boot.web.codec.CodecCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.CustomConversions;
import org.springframework.data.r2dbc.config.AbstractR2dbcConfiguration;
import org.springframework.data.r2dbc.convert.EnumWriteSupport;
import org.springframework.data.r2dbc.convert.R2dbcCustomConversions;
import org.springframework.data.r2dbc.dialect.PostgresDialect;
import org.springframework.data.r2dbc.dialect.R2dbcDialect;
import pe.com.eshs.dev.stockapi.domain.model.Alert;

import java.sql.Driver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import static io.r2dbc.postgresql.PostgresqlConnectionFactoryProvider.POSTGRESQL_DRIVER;
import static io.r2dbc.spi.ConnectionFactoryOptions.DRIVER;

@Configuration
public class PostgreConfigEnum extends AbstractR2dbcConfiguration {

  @Override
  protected List<Object> getCustomConverters() {
    return List.of(

            new EnumWriteConverter(),
            new EnumActionWriteConverter()
    );
  }

  static class EnumWriteConverter extends EnumWriteSupport<Alert.AlertCondition> {

  }


  static class EnumActionWriteConverter extends EnumWriteSupport<Alert.AlertAction> {

  }
  @Value("${spring.r2dbc.host:localhost}")
  private String host;

  @Value("${spring.r2dbc.port:5432}")
  private int port;

  @Value("${spring.r2dbc.database}")
  private String database;

  @Value("${spring.r2dbc.username}")
  private String username;

  @Value("${spring.r2dbc.password}")
  private String password;

  @Bean
  public ConnectionFactory connectionFactory() {
    return new PostgresqlConnectionFactory(
            PostgresqlConnectionConfiguration.builder()
                    .host(host)
                    .port(port)
                    .database(database)
                    .username(username)
                    .password(password)
                    .codecRegistrar(EnumCodec.builder()
                            .withEnum("alert_condition", Alert.AlertCondition.class)
                            .withEnum("alert_action", Alert.AlertAction.class)
                            .build())
                    .build()
    );
  }

}
