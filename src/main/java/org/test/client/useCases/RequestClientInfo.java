package org.test.client.useCases;

import org.test.client.models.Client;
import org.test.client.models.MenuClientInfo;
import org.test.reservation.interfaces.Menu;
import org.test.utils.ColorTextFormat;
import org.test.utils.ScannerSingleton;

import java.util.Scanner;

public class RequestClientInfo implements Menu {

    private final ClientList clientList = new ClientList();
    private final Scanner scanner = ScannerSingleton.getInstance().getScanner();
    private static Client infoClient = null;

    private void menu() {
        infoClient = new Client();
        System.out.print(ColorTextFormat.greenColor("Client Info (yes/no): "));
        String option = scanner.next();
        if(option.equals("no")) return;
        System.out.println();
        for(MenuClientInfo clientInfo: MenuClientInfo.values()) {
            System.out.print(clientInfo.getValue());
            String value = scanner.next();

            if(clientInfo.toString().equals(MenuClientInfo.ID.toString())) {
                Client clientFound = clientList.getClientById(value);
                if(clientFound == null) {
                    infoClient.setId(value);
                    continue;
                }
                infoClient = clientFound;
                System.out.println(ColorTextFormat.redColor("Info Client Found"));
                break;
            } else if(clientInfo.toString().equals(MenuClientInfo.NAME.toString())) infoClient.setName(value);
            else if(clientInfo.toString().equals(MenuClientInfo.LAST_NAME.toString())) infoClient.setLastName(value);
        }
        if(infoClient.getId() != null) this.clientList.add(infoClient);
    }

    public static Client getInfoClient() {
        return infoClient;
    }

    @Override
    public void show() {
        this.menu();
    }
}
