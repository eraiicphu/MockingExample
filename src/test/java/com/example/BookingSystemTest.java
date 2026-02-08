package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class BookingSystemTest {

    @Mock
    private TimeProvider timeProvider;

    @Mock
    private RoomRepository roomRepository;

    @Mock
    private NotificationService notificationService;

    @Mock
    private Room room;

    private BookingSystem bookingSystem;


    @Test
    void bookingSystemTestHappyCase()
    {
        //Preconditions
        room = new Room("101", "101");

        Mockito.when(timeProvider.getCurrentTime()).thenReturn(LocalDateTime.now());
        Mockito.when(roomRepository.findById("101")).thenReturn(Optional.of(room));

        bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);

        //Execution
        bookingSystem.bookRoom("101", LocalDateTime.now(), LocalDateTime.now().plusHours(1));
    }

    @Test
    void bookingSystemTestUnhappyCaseStartTimeIsNull(){

        //Preconditions

        bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);

        //Execution
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookingSystem.bookRoom("101", null, LocalDateTime.now().plusHours(1)));

    }
    @Test
    void bookingSystemTestUnhappyCaseEndTimeIsNull(){

        //Preconditions

        bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);

        //Execution
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookingSystem.bookRoom("101", LocalDateTime.now(), null));

    }
    @Test
    void bookingSystemTestUnhappyCaseRoomIsNull(){

        //Preconditions

        bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);

        //Execution
        Assertions.assertThrows(IllegalArgumentException.class, () -> bookingSystem.bookRoom(null, LocalDateTime.now(), LocalDateTime.now().plusHours(1)));

    }
    @Test
    void bookingSystemTestUnhappyCaseStartTimeIsBeforeCurrentTime()
    {
        //Preconditions
        room = new Room("101", "101");

        Mockito.when(timeProvider.getCurrentTime()).thenReturn(LocalDateTime.now());


        bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);

        //Execution
        Assertions.assertThrows(IllegalArgumentException.class, () ->bookingSystem.bookRoom("101", LocalDateTime.now().minusHours(1), LocalDateTime.now().plusHours(1)));
    }
    @Test
    void bookingSystemTestUnhappyCaseEndtimeIsBeforeStartTime()
    {
        //Preconditions
        room = new Room("101", "101");

        Mockito.when(timeProvider.getCurrentTime()).thenReturn(LocalDateTime.now());


        bookingSystem = new BookingSystem(timeProvider, roomRepository, notificationService);

        //Execution
        Assertions.assertThrows(IllegalArgumentException.class, () ->bookingSystem.bookRoom("101", LocalDateTime.now().plusHours(2), LocalDateTime.now().plusHours(1)));
    }



}