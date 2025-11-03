package pe.com.eshs.dev.stockapi.infrastructure.in.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import pe.com.eshs.dev.stockapi.domain.command.CreateAlertCommand;
import pe.com.eshs.dev.stockapi.domain.model.Alert;
import pe.com.eshs.dev.stockapi.domain.port.in.CreateAlertUseCase;
import pe.com.eshs.dev.stockapi.domain.port.in.FindAlertUseCase;
import pe.com.eshs.dev.stockapi.domain.port.in.UpdateAlertUseCase;
import pe.com.eshs.dev.stockapi.infrastructure.in.dto.AlertDto;
import reactor.core.publisher.Mono;

@RequestMapping("/alerts")
@RestController
@RequiredArgsConstructor
@Slf4j
public class RestAlertController {
  private final CreateAlertUseCase createAlertUseCase;
  private final UpdateAlertUseCase updateAlertUseCase;
  private final FindAlertUseCase findAlertUseCase;

  @PostMapping
  public Mono<Void> createAlert(@RequestBody AlertDto.CreateAlertRequest request) {
    var command = request.toCommand();
    log.info("Received create alert request: {}", command);
    return createAlertUseCase.execute(command);
  }

  @PutMapping("/{id}")
  public Mono<Void> updateAlert(
      @PathVariable String id, @RequestBody AlertDto.UpdateAlertRequest request) {
    return updateAlertUseCase.execute(request.toCommand(id));
  }

  @GetMapping("/{id}")
  public Mono<Alert> findAlert(@PathVariable String id) {
    return findAlertUseCase.execute(Alert.AlertId.fromString(id));
  }
}
