import 'package:api_rest_2/providers/rick_morty_provider.dart';
import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';
import 'package:provider/provider.dart';

class HomeScreen extends StatefulWidget {
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {
  bool isLoading = false;

  @override
  void initState() {
    super.initState();
    RickMortyProvider().obtenerPersonajes();
  }

  @override
  Widget build(BuildContext context) {
    // Puedes acceder a tu provider aquí con:
    // final rickMortyProvider = context.watch<RickMortyProvider>();

    return Scaffold(
      appBar: AppBar(
        title: const Text('Rick & Morty'),
        centerTitle: true,
      ),
      body: Center(
        child: ElevatedButton(
          onPressed: () {
            // Usa context.push si quieres poder volver atrás con flecha en el AppBar
            context.push('/detalle'); 
          },
          child: const Text('Ir a Detalle'),
        ),
      ),
    );
  }
}
