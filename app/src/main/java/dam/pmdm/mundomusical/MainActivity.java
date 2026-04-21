package dam.pmdm.mundomusical;

import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.google.android.material.navigation.NavigationView;
import dam.pmdm.mundomusical.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.appBarMain.toolbar);

        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;

        // Definimos los destinos raíz (donde se ve la hamburguesa)
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_generos,
                R.id.nav_playlists,
                R.id.nav_artistas,
                R.id.nav_mis_listas,
                R.id.nav_favoritos)
                .setOpenableLayout(drawer)
                .build();

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);

        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();

            // Configura la Toolbar para que cambie el título automáticamente
            NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);

            // Esto vincula el menú lateral con el controlador de navegación
            NavigationUI.setupWithNavController(navigationView, navController);

            // Personalizamos el comportamiento para el botón de salir
            navigationView.setNavigationItemSelectedListener(item -> {
                int id = item.getItemId();

                if (id == R.id.nav_salir) {
                    mostrarDialogoSalir();
                    return false; // Devolvemos false para que "Salir" no se quede marcado como 'seleccionado'
                }

                // Navegamos al fragment cuyo ID coincida con el ID del item del menú
                boolean handled = NavigationUI.onNavDestinationSelected(item, navController);

                if (handled) {
                    drawer.closeDrawers();
                }

                return handled;
            });
        }
    }

    private void mostrarDialogoSalir() {
        new AlertDialog.Builder(this)
                .setTitle("Cerrar Aplicación")
                .setMessage("¿Deseas salir de Mundo Musical?")
                .setPositiveButton("Sí, salir", (dialog, which) -> finish())
                .setNegativeButton("Cancelar", null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);
        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();
            return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                    || super.onSupportNavigateUp();
        }
        return super.onSupportNavigateUp();
    }
}