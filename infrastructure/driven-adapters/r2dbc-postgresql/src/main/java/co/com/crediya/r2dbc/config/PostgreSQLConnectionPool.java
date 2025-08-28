package co.com.crediya.r2dbc.config;

import co.com.crediya.r2dbc.UserEntity;
import io.r2dbc.pool.ConnectionPool;
import io.r2dbc.pool.ConnectionPoolConfiguration;
import io.r2dbc.postgresql.PostgresqlConnectionConfiguration;
import io.r2dbc.postgresql.PostgresqlConnectionFactory;
import io.r2dbc.spi.ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import io.r2dbc.spi.ConnectionFactories;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;


import java.time.Duration;

@Configuration
@EnableR2dbcRepositories(basePackages = "co.com.crediya.r2dbc")
public class PostgreSQLConnectionPool {

    @Bean
    public ConnectionFactory connectionFactory(PostgresqlConnectionProperties props) {
        return ConnectionFactories.get(
                String.format("r2dbc:postgresql://%s:%s@%s:%d/%s",
                        props.username(),
                        props.password(),
                        props.host(),
                        props.port(),
                        props.database()
                )
        );
    }

    @Bean
    public R2dbcEntityTemplate r2dbcEntityTemplate(ConnectionFactory connectionFactory) {
        return new R2dbcEntityTemplate(connectionFactory);
    }
}