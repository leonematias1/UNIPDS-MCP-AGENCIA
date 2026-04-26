package dev.ia.travel;

import io.quarkiverse.mcp.server.Tool;
import io.quarkiverse.mcp.server.ToolArg;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class BookingTolls {

    @Inject
    BookingService bookingService;

    @Tool(
            name = "get_booking_details",
            description = "Obtém os detalhes completos de uma reserva com base no bookingId"
    )
    public String getBookingDetails(
            @ToolArg(description = "O ID numérico único da reserva (ex: 12345)") long bookingId) {

        return bookingService.getBookingDetails(bookingId)
                .map(Booking::toString)
                .orElse("Reserva com o ID " + bookingId + " não encontrada.");
    }

    @Tool(
            name = "cancel_reservation",
            description = "Cancela uma reserva existente"
    )
    public String cancelBooking(
            @ToolArg(description = "O ID numérico único da reserva (ex: 12345)") long bookingId,
            @ToolArg(description = "Usuário que está tentando cancelar a reserva") String name) {

        return bookingService.cancelBooking(bookingId, name)
                .map(booking -> "Reserva " + bookingId + " cancelada com sucesso. Status atual: " + booking.status())
                .orElse("Não foi possível cancelar a reserva. Verifique o ID e permissões.");
    }

    @Tool(
            name = "list_packages_by_category",
            description = "Lista os pacotes de viagem disponíveis para uma determinada categoria"
    )
    public String listPackagesByCategory(
            @ToolArg(description = "Categoria utilizada como filtro (ex: ADVENTURE, TREASURES)") Category category) {

        List<Booking> packages = bookingService.findPackagesByCategory(category);

        if (packages.isEmpty()) {
            return "Nenhum pacote encontrado para a categoria: " + category;
        }

        return "Pacotes encontrados para a categoria '" + category + "': " +
                packages.stream()
                        .map(Booking::destination)
                        .toList();
    }
}
