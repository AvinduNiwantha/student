package lk.ousl.student;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {
    @Mock StudentRepository repo;
    @InjectMocks StudentController controller;

    @Test
    void createAndUpdate() {
        when(repo.save(any())).thenAnswer(i -> i.getArgument(0));
        Student s = controller.create(new StudentRequest("A", "a@x.lk"));
        assertEquals("A", s.getName());
        when(repo.findById(1L)).thenReturn(Optional.of(s));
        assertEquals("B", controller.update(1L, new StudentRequest("B", "b@x.lk")).getName());
    }

    @Test
    void readAndDelete() {
        Student s = new Student();
        when(repo.findById(1L)).thenReturn(Optional.of(s));
        controller.all();
        controller.delete(1L);
        verify(repo).delete(s);
    }
            @Test
    void studentGetters() {
        Student s = new Student();
        s.setEmail("a@x.lk");
        assertEquals("a@x.lk", s.getEmail());
        assertNull(s.getId());
    }
}
