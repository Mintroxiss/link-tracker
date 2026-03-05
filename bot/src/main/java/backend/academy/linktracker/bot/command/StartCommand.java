package backend.academy.linktracker.bot.command;

import com.pengrad.telegrambot.model.Chat;
import com.pengrad.telegrambot.model.Update;
import com.pengrad.telegrambot.request.SendMessage;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(0)
public class StartCommand implements Command {
    @Override
    public String command() {
        return "/start";
    }

    @Override
    public String description() {
        return "Запуск бота";
    }

    @Override
    public SendMessage handle(Update update) {
        Chat chat = update.message().chat();
        long chatId = chat.id();
        return new SendMessage(
            chatId,
            "Добро пожаловать, %s!%nИспользуйте /help, чтобы увидеть доступные команды".formatted(chat.username())
        );
    }
}
