package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //cazul pentru 2 parametri
        if (args.length == 2) {
            //facem filewriter
            FileWriter fw = null;
            try {
                fw = new FileWriter(args[1] + ".out");
            } catch (IOException e) {
                System.out.println("Output file error");
                return;
            }
            //facem commandsPlatform
            CommandsPlatform commandsPlatform = new CommandsPlatform(fw);
            //aflam tipul path ului pe baza args[0]
            PathTypes pathType = null;
            pathType = PathTypes.valueOf(args[0].toUpperCase());

            //args[1] e calea fisierului
            try (BufferedReader br = new BufferedReader(new FileReader(args[1] + ".in"))) {
                //linia curenta
                String line;
                //numarul liniei de citit
                int lineNumber = 0;
                //boolean pt prima linie
                boolean firstLine = true;
                //citim fiecare linie din input
                while ((line = br.readLine()) != null) {
                    //sarim peste header
                    if (firstLine == true) {
                        firstLine = false;
                        continue;
                    }
                    //incrementam nr de linii
                    lineNumber++;
                    //impartim dupa pipe
                    String[] lineSplit = line.split("\\|");
                    //lista de parametri ai comenzii
                    List<String> params = new ArrayList<>();
                    //adaugam comenzile in lista
                    for (int i = 0; i < lineSplit.length; i++) {
                        //facem trim pe fiecare
                        params.add(lineSplit[i].trim());
                    }
                    //luam pe rand fiecare path

                    //pt SERVERS
                    if (pathType == PathTypes.SERVERS) {
                        //pt comanda 1
                        if (params.get(0).equals("ADD SERVER")) {
                            commandsPlatform.addServer(params, lineNumber);
                        }
                    }

                    //pt GROUPS
                    else if (pathType == PathTypes.GROUPS) {
                        //pt comanda 1
                        if (params.get(0).equals("ADD GROUP")) {
                            //cream o comanda pt addGroup
                            Command addGroupCommand = new AddGroupCommand();
                            //o executam
                            addGroupCommand.execute(commandsPlatform, params, lineNumber);
                        }
                        //pt comanda 2
                        else if (params.get(0).equals("FIND GROUP")) {
                            commandsPlatform.findGroup(params, lineNumber);
                        }
                        //pt comanda 3
                        else if (params.get(0).equals("REMOVE GROUP")) {
                            commandsPlatform.removeGroup(params, lineNumber);
                        }
                        //pt comanda 4
                        else if (params.get(0).equals("ADD MEMBER")) {
                            //cream o comanda pt addMember
                            Command addMemberCommand = new AddMemberCommand();
                            //o executam
                            addMemberCommand.execute(commandsPlatform, params, lineNumber);
                        }
                        //pt comanda 5
                        else if (params.get(0).equals("FIND MEMBER")) {
                            commandsPlatform.findMember(params, lineNumber);
                        }
                        //pt comanda 6
                        else if (params.get(0).equals("REMOVE MEMBER")) {
                            commandsPlatform.removeMember(params, lineNumber);
                        }
                    }

                    //pt LISTENER
                    else if (pathType == PathTypes.LISTENER) {
                        //pt comanda 1
                        if (params.get(0).equals("ADD EVENT")) {
                            commandsPlatform.addEvent(params, lineNumber);
                        }
                    }
                }
            } catch (IOException e) {
                System.out.println("File reading error");
            }
            //inchidem fw
            try {
                fw.close();
            } catch (IOException e) {
                System.out.println("File close error");
            }
        }

        //cazul pentru 4 parametri
        else if (args.length == 4) {
            //facem filewriters pt fiecare categorie
            FileWriter fwServers = null;
            FileWriter fwGroups = null;
            FileWriter fwListeners = null;
            try {
                fwServers = new FileWriter(args[1] + ".out");
                fwGroups = new FileWriter(args[2] + ".out");
                fwListeners = new FileWriter(args[3] + ".out");
            } catch (IOException e) {
                System.out.println("Output file error");
                return;
            }
            //cream platformele pt fiecare categorie
            CommandsPlatform serversPlatform = new CommandsPlatform(fwServers);
            CommandsPlatform groupsPlatform = new CommandsPlatform(fwGroups);
            CommandsPlatform listenersPlatform = new CommandsPlatform(fwListeners);

            //aflam tipul path ului pe baza args[0]
            PathTypes pathType4 = PathTypes.valueOf(args[0].toUpperCase());
            //args[1] e calea fisierului pt SERVERS
            try (BufferedReader br = new BufferedReader(new FileReader(args[1] + ".in"))) {
                //linia curenta
                String line;
                //numarul liniei de citit
                int lineNumber = 0;
                //boolean pt prima linie
                boolean firstLine = true;
                //citim fiecare linie din input
                while ((line = br.readLine()) != null) {
                    //sarim peste header
                    if (firstLine == true) {
                        firstLine = false;
                        continue;
                    }
                    //incrementam nr de linii
                    lineNumber++;
                    //impartim dupa pipe
                    String[] lineSplit = line.split("\\|");
                    //lista de parametri ai comenzii
                    List<String> params = new ArrayList<>();
                    //adaugam comenzile in lista
                    for (int i = 0; i < lineSplit.length; i++) {
                        //facem trim pe fiecare
                        params.add(lineSplit[i].trim());
                    }

                    //pt comanda 1
                    if (params.get(0).equals("ADD SERVER")) {
                        serversPlatform.addServer(params, lineNumber);
                    }
                }
            } catch (IOException e) {
                System.out.println("Servers file reading error");
            }

            //args[2] e calea fisierului pt GROUPS
            try (BufferedReader br = new BufferedReader(new FileReader(args[2] + ".in"))) {
                //linia curenta
                String line;
                //numarul liniei de citit
                int lineNumber = 0;
                //boolean pt prima linie
                boolean firstLine = true;
                //citim fiecare linie din input
                while ((line = br.readLine()) != null) {
                    //sarim peste header
                    if (firstLine == true) {
                        firstLine = false;
                        continue;
                    }
                    //incrementam nr de linii
                    lineNumber++;
                    //impartim dupa pipe
                    String[] lineSplit = line.split("\\|");
                    //lista de parametri ai comenzii
                    List<String> params = new ArrayList<>();
                    //adaugam comenzile in lista
                    for (int i = 0; i < lineSplit.length; i++) {
                        //facem trim pe fiecare
                        params.add(lineSplit[i].trim());
                    }

                    //pt comanda 1
                    if (params.get(0).equals("ADD GROUP")) {
                        //cream o comanda pt addGroup
                        Command addGroupCommand4 = new AddGroupCommand();
                        //o executam
                        addGroupCommand4.execute(groupsPlatform, params, lineNumber);
                    }
                    //pt comanda 2
                    else if (params.get(0).equals("FIND GROUP")) {
                        groupsPlatform.findGroup(params, lineNumber);
                    }
                    //pt comanda 3
                    else if (params.get(0).equals("REMOVE GROUP")) {
                        groupsPlatform.removeGroup(params, lineNumber);
                    }
                    //pt comanda 4
                    else if (params.get(0).equals("ADD MEMBER")) {
                        //cream o comanda pt addMember
                        Command addMemberCommand4 = new AddMemberCommand();
                        //o executam
                        addMemberCommand4.execute(groupsPlatform, params, lineNumber);
                    }
                    //pt comanda 5
                    else if (params.get(0).equals("FIND MEMBER")) {
                        groupsPlatform.findMember(params, lineNumber);
                    }
                    //pt comanda 6
                    else if (params.get(0).equals("REMOVE MEMBER")) {
                        groupsPlatform.removeMember(params, lineNumber);
                    }
                }
            } catch (IOException e) {
                System.out.println("Groups file reading error");
            }
            //args[3] e calea fisierului pt LISTENER
            try (BufferedReader br = new BufferedReader(new FileReader(args[3] + ".in"))) {
                //linia curenta
                String line;
                //numarul liniei de citit
                int lineNumber = 0;
                //boolean pt prima linie
                boolean firstLine = true;
                //citim fiecare linie din input
                while ((line = br.readLine()) != null) {
                    //sarim peste header
                    if (firstLine == true) {
                        firstLine = false;
                        continue;
                    }
                    //incrementam nr de linii
                    lineNumber++;
                    //impartim dupa pipe
                    String[] lineSplit = line.split("\\|");
                    //lista de parametri ai comenzii
                    List<String> params = new ArrayList<>();
                    //adaugam comenzile in lista
                    for (int i = 0; i < lineSplit.length; i++) {
                        //facem trim pe fiecare
                        params.add(lineSplit[i].trim());
                    }
                    //pt comanda 1
                    if (params.get(0).equals("ADD EVENT")) {
                        listenersPlatform.addEvent(params, lineNumber);
                    }
                }
            } catch (IOException e) {
                System.out.println("Listeners file reading error");
            }
            //inchidem fw urile
            try {
                fwServers.close();
                fwGroups.close();
                fwListeners.close();
            } catch (IOException e) {
                System.out.println("File close error");
            }
        }
    }
}