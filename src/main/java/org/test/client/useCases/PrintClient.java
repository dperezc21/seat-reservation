package org.test.client.useCases;

import org.test.client.models.Client;
import org.test.utils.ColorTextFormat;
import org.test.utils.PrintFormat;

public class PrintClient implements PrintFormat<Client> {

    @Override
    public void print(Client client) {
        System.out.println(ColorTextFormat.greenColor("Client Info"));
        System.out.println("Identification: "+ client.getId());
        System.out.println("Nombre: "+ client.getName());
        System.out.println("Apellido: " + client.getLastName());
        System.out.println(ColorTextFormat.redColor("----------//----------"));
        System.out.println();
    }
}
