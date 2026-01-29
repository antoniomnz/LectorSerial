import com.fazecast.jSerialComm.SerialPort;
import com.fazecast.jSerialComm.SerialPortDataListener;
import com.fazecast.jSerialComm.SerialPortEvent;

import java.util.Arrays;
import java.util.Scanner;

import static java.lang.Thread.sleep;

public class LectorSerial {

    public static void main(String[] args) {

        SerialPort[] puertos = SerialPort.getCommPorts();

        for(int i = 0; i < puertos.length; i++){
            System.out.println(i+ ") " + puertos[i].toString());
        }

        System.out.println("¿Cuál desea seleccionar para leer?");

        Scanner s = new Scanner(System.in);
        int indice = s.nextInt();

        System.out.println("Se seleccionó el puerto" + " " + indice);

        puertos[indice].setBaudRate(115200);
        puertos[indice].openPort();
        puertos[indice].addDataListener(new SerialPortDataListener() {
            @Override
            public int getListeningEvents() {
                return SerialPort.LISTENING_EVENT_DATA_RECEIVED;
            }

            @Override
            public void serialEvent(SerialPortEvent e) {
                String texto = new String(e.getReceivedData());
                System.out.print(texto);
            }
        });

        while(true){
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
