package org.example;

import java.util.List;

public class AddMemberCommand extends Command {
    //implementam metoda execute()
    public void execute(CommandsPlatform platform, List<String> params, int lineNumber) {
        //apelam functia din platforma
        platform.addMember(params, lineNumber);
    }
}
