package org.exodusstudio.frostbite.common.commands;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.commands.suggestions.SuggestionContext;
import org.exodusstudio.frostbite.common.contracts.ContractAttributes;

import java.util.concurrent.CompletableFuture;

public class FragmentArgument implements SerializableArgument.ContextFree<String> {
    public static final FragmentArgument INSTANCE = new FragmentArgument();
    public static final SerializableArgument.Type<FragmentArgument> TYPE = SerializableArgument.singletonType(INSTANCE);

    public static ArgumentType<String> create() {
        return INSTANCE.toBrigadier();
    }

    @Override
    public SerializableArgument.Type<FragmentArgument> type() {
        return TYPE;
    }

    @Override
    public CompletableFuture<Suggestions> listSuggestions(CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) {
        return SuggestionContext.suggest(ContractAttributes.ATTRIBUTES.keySet(), builder);
    }

    @Override
    public String parse(StringReader reader) throws CommandSyntaxException {
        return StringArgumentType.string().parse(reader);
    }
}
