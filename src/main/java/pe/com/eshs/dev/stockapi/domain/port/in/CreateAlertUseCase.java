package pe.com.eshs.dev.stockapi.domain.port.in;

import pe.com.eshs.dev.stockapi.domain.command.CreateAlertCommand;
import reactor.core.publisher.Mono;

public interface CreateAlertUseCase {
    Mono<Void> execute(CreateAlertCommand command);
}
