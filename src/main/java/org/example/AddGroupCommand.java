package org.example;

import java.util.List;

public class AddGroupCommand extends Command {
    //implementam metoda execute()
    public void execute(CommandsPlatform platform, List<String> params, int lineNumber) {
        //apelam functia din platforma
        platform.addGroup(params, lineNumber);
    }
}
