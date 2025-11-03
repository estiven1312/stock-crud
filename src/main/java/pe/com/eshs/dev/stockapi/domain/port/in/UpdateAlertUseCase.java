package pe.com.eshs.dev.stockapi.domain.port.in;

import pe.com.eshs.dev.stockapi.domain.command.CreateAlertCommand;
import pe.com.eshs.dev.stockapi.domain.command.UpdateAlertCommand;
import reactor.core.publisher.Mono;

public interface UpdateAlertUseCase {
    Mono<Void> execute(UpdateAlertCommand command);
}
