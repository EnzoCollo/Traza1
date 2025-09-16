import Entidades.*;
import Repositorios.*;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();
        Pais Argentina = Pais.builder().nombrePais("Argentina").build();

        Provincia BuenosAires = Provincia.builder().nombreProvincia("Buenos Aires").paisProv(Argentina).build();
        Provincia Cordoba = Provincia.builder().nombreProvincia("Córdoba").paisProv(Argentina).build();

        Localidad CABA = Localidad.builder().nombreLocalidad("CABA").provinciaLoc(BuenosAires).build();
        Localidad LaPlata = Localidad.builder().nombreLocalidad("La Plata").provinciaLoc(BuenosAires).build();
        Localidad CordobaCapital = Localidad.builder().nombreLocalidad("Córdoba Capital").provinciaLoc(Cordoba).build();
        Localidad CiudadMendoza = Localidad.builder().nombreLocalidad("Ciudad de Mendoza").provinciaLoc(Provincia.builder().nombreProvincia("Mendoza").paisProv(Argentina).build()).build();

        Domicilio domicilio1 = Domicilio.builder().calle("Calle 1").numero("100").cp(1000).localidadDom(CABA).build();
        Domicilio domicilio2 = Domicilio.builder().calle("Calle 2").numero("200").cp(2000).localidadDom(LaPlata).build();
        Domicilio domicilio3 = Domicilio.builder().calle("Calle 3").numero("300").cp(3000).localidadDom(CordobaCapital).build();
        Domicilio domicilio4 = Domicilio.builder().calle("Calle 4").numero("400").cp(4000).localidadDom(CiudadMendoza).build();

        Sucursal sucursal1 = Sucursal.builder().nombre("Sucursal 1").domicilioSuc(domicilio1).build();
        Sucursal sucursal2 = Sucursal.builder().nombre("Sucursal 2").domicilioSuc(domicilio2).build();
        Sucursal sucursal3 = Sucursal.builder().nombre("Sucursal 3").domicilioSuc(domicilio3).build();
        Sucursal sucursal4 = Sucursal.builder().nombre("Sucursal 4").domicilioSuc(domicilio4).build();

        Empresa empresa1 = Empresa.builder().nombre("Empresa 1").cuit(20218406).sucursales(new HashSet<>(Set.of(sucursal1, sucursal2))).build();
        Empresa empresa2 = Empresa.builder().nombre("Empresa 2").cuit(20218406).sucursales(new HashSet<>(Set.of(sucursal3, sucursal4))).build();

        sucursal1.setEmpresaSuc(empresa1);
        sucursal2.setEmpresaSuc(empresa1);
        sucursal3.setEmpresaSuc(empresa2);
        sucursal4.setEmpresaSuc(empresa2);

        empresaRepository.save(empresa1);
        empresaRepository.save(empresa2);

        System.out.println("Empresas guardadas:");
        List<Empresa> todasLasEmpresas = empresaRepository.findAll();
        todasLasEmpresas.forEach(System.out::println);

        Optional<Empresa> empresaEncontrada = empresaRepository.findById(1L);
        empresaEncontrada.ifPresent(e -> System.out.println("Empresa encontrada por ID 1: " + e));

        List<Empresa> empresasPorNombre = empresaRepository.genericFindByField("nombre", "Empresa 1");
        System.out.println("Empresas encontradas llamadas 'Empresa1':");
        empresasPorNombre.forEach(System.out::println);

        Empresa empresaActualizada = Empresa.builder()
                .id(1L)
                .nombre("Empresa 1 Actualizada")
                .RazonSocial("Razon Social 1 Actualizada")
                .cuit(20218406)
                .sucursales(empresa1.getSucursales())
                .build();

        empresaRepository.genericUpdate(1L, empresaActualizada);
        Optional<Empresa> empresaVerificada = empresaRepository.findById(1L);
        empresaVerificada.ifPresent(e -> System.out.println("Empresa después de la actualización: " + e));

        empresaRepository.genericDelete(1L);
        Optional<Empresa> empresaEliminada = empresaRepository.findById(1L);
        if (empresaEliminada.isEmpty()) {
            System.out.println("La empresa con ID 1 ha sido eliminada.");
        }

        System.out.println("Todas las empresas después de la eliminación:");
        List<Empresa> empresasRestantes = empresaRepository.findAll();
        empresasRestantes.forEach(System.out::println);
        System.out.println("Sucursales de una empresa determinada");

        Optional<Empresa> empresa = empresaRepository.findById(2L);
        if (empresa.isPresent()) {
            System.out.println("Sucursales de la empresa con ID "+ 2L + ":");
            Set<Sucursal> sucursales = empresa.get().getSucursales();
            sucursales.forEach(System.out::println);
        } else {
            System.out.println("Empresa con ID " + 2L + " no encontrada.");
        }
    }
}
