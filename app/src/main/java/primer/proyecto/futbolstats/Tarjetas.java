package primer.proyecto.futbolstats;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

public class Tarjetas {

    public static TextView crear(Context context, String texto, boolean resaltada) {
        Resources res = context.getResources();
        int horizontal = res.getDimensionPixelSize(R.dimen.padding_tarjeta_horizontal);
        int vertical = res.getDimensionPixelSize(R.dimen.padding_tarjeta_vertical);

        TextView tarjeta = new TextView(context);
        tarjeta.setText(texto);
        tarjeta.setTextColor(ContextCompat.getColor(context,
                resaltada ? R.color.acento_verde : R.color.texto_principal));
        tarjeta.setTextSize(TypedValue.COMPLEX_UNIT_PX, res.getDimension(R.dimen.texto_tarjeta));
        tarjeta.setPadding(horizontal, vertical, horizontal, vertical);
        tarjeta.setBackground(ContextCompat.getDrawable(context, R.drawable.card_bg));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, res.getDimensionPixelSize(R.dimen.margen_entre_tarjetas));
        tarjeta.setLayoutParams(params);
        return tarjeta;
    }
}