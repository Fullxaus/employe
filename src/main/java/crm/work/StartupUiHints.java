package crm.work;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupUiHints implements CommandLineRunner {

  private static final Logger log = LoggerFactory.getLogger(StartupUiHints.class);

  @Value("${server.port}")
  private int serverPort;

  @Override
  public void run(String... args) {
    log.info(
        "Веб-интерфейс: http://localhost:{}/employees  (ещё: / и /employe). JSON API: /api/employees",
        serverPort);
  }
}
