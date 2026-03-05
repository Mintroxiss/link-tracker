package backend.academy.linktracker.bot.command;

import com.pengrad.telegrambot.model.Update;
import com.pengrad.telegrambot.request.SendMessage;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import java.util.stream.Collectors;

@Component
@Order(1)
public class HelpCommand implements Command {
    private final CommandRegistry commandRegistry;

    // Если мы будем использовать List<Command>, то команда Help не будет сама себя выводить из-за селф инджекта,
    public HelpCommand(@Lazy CommandRegistry commandRegistry) {
        this.commandRegistry = commandRegistry;
    }

    @Override
    public String command() {
        return "/help";
    }

    @Override
    public String description() {
        return "Вывод списка доступных команд";
    }

    @Override
    public SendMessage handle(Update update) {
        long chatId = update.message().chat().id();
        String text = commandRegistry.getAll().stream()
            .map(cmd -> String.format("%s - %s", cmd.command(), cmd.description().toLowerCase()))
            .collect(Collectors.joining("\n"));
        return new SendMessage(chatId, text);
    }
}
