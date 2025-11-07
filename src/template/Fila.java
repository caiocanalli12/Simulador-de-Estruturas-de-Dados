package template;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import static br.com.davidbuzatto.jsge.core.engine.EngineFrame.BLACK;
import br.com.davidbuzatto.jsge.geom.Rectangle;
import br.com.davidbuzatto.jsge.image.Image;
import br.com.davidbuzatto.jsge.imgui.GuiButton;
import br.com.davidbuzatto.jsge.imgui.GuiInputDialog;
import br.com.davidbuzatto.jsge.math.Vector2;
import java.awt.Color;

public class Fila extends EngineFrame {

    private int[] elementos;
    private int next;
    private int contador;

    private GuiInputDialog inputPush;
    private GuiButton enqueue;
    private GuiButton dequeue;

    private Rectangle contorno;
    private Rectangle rec;

    private Color corFundo;

    public Fila() {
        super(800, 450, "Fila", 60, true);
    }

    @Override
    public void create() {
        corFundo = new Color(153, 255, 255);

        elementos = new int[10];
        contador = 0;
        next = 0;

        enqueue = new GuiButton(150, 350, 100, 50, "Enqueue", this);
        dequeue = new GuiButton(300, 350, 100, 50, "Dequeue", this);
        inputPush = new GuiInputDialog("Inserir números", "", "Cancelar", true, this);


        contorno = new Rectangle(150, 50, 100, 250);
        rec = new Rectangle(contorno.x - 5, contorno.y - 5,
                contorno.width + 10, contorno.height + 10);
    }

    @Override
    public void update(double delta) {

        enqueue.update(delta);
        dequeue.update(delta);
        inputPush.update(delta);


        if (enqueue.isMousePressed()) {
            inputPush.setText("");
            inputPush.show();
        }

        if (inputPush.isCloseButtonPressed() || inputPush.isCancelButtonPressed()) {
            inputPush.hide();
            inputPush.setText("");
        }

        // enqueue
        if ((inputPush.isOkButtonPressed() || inputPush.isEnterKeyPressed()) && inputPush.isVisible()) {
            String valor = inputPush.getValue();
            if (valor != null) {
                valor = valor.trim();

                try {
                    int numero = Integer.parseInt(valor);

                    if (contador < elementos.length) {
                        elementos[contador] = numero;
                        contador++;

                        if (contador == 1) {
                            next = elementos[0];
                        }

                        inputPush.hide();
                    } else {
                        inputPush.setText("⚠️ Fila cheia!");
                    }

                } catch (NumberFormatException e) {
                    inputPush.setText("⚠️ Precisa ser um número inteiro");
                }
            }
        }

        // dequeue
        if (dequeue.isMousePressed()) {
            if (contador > 0) {

                int removido = elementos[0];


                for (int i = 0; i < contador - 1; i++) {
                    elementos[i] = elementos[i + 1];
                }

                contador--;

                if (contador > 0) {
                    next = elementos[0];
                } else {
                    next = 0;
                }

            } else {
                inputPush.setText("⚠️ Fila vazia!");
                inputPush.show();
            }
        }
    }

    @Override
    public void draw() {

        clearBackground(corFundo);

        enqueue.draw();
        dequeue.draw();
        inputPush.draw();

        drawRectangle(rec, BLACK);
        desenharFila(contorno, elementos);

        drawText("FILA DE 10 ELEMENTOS", 400, 100, 30, BLACK);
        drawText("Caio Canalli\nOrientação e Engine: Prof. Dr. David Buzatto", 10, 430, 10, BLACK);

    }

    //assim como na pilha, fixo em 10 elementos
    private void desenharFila(Rectangle contorno, int[] array) {
        contorno.draw(this, BLACK);
        double tamanhoElemento = contorno.height / elementos.length;

        for (int i = 0; i < contador; i++) {
            double yPos = contorno.y + contorno.height - (i + 1) * tamanhoElemento;
            double xPos = contorno.x + 10;

            drawText(Integer.toString(elementos[i]), new Vector2(xPos, yPos + 7), 20, BLACK);

            drawRectangle(new Rectangle(contorno.x, yPos, contorno.width, tamanhoElemento), BLACK);
        }

        if (contador > 0) {
            drawText("Próximo a sair: " + next, new Vector2(contorno.x + 120, contorno.y + 10), 20, BLACK);
        }
    }

    public static void main(String[] args) {
        new Fila();
    }
}