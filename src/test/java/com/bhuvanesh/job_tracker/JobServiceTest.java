package com.bhuvanesh.job_tracker;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import com.bhuvanesh.job_tracker.dto.JobRequest;
import com.bhuvanesh.job_tracker.entity.*;
import com.bhuvanesh.job_tracker.repository.*;
import com.bhuvanesh.job_tracker.service.*;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JobServiceTest {

    @Mock
    private JobRepository jobRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private JobService jobService;

    private User testUser;
    private Job testJob;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1L)
                .email("b@test.com")
                .name("Bhuvanesh")
                .password("hashed_password")
                .build();

        testJob = Job.builder()
                .id(1L)
                .company("TCS")
                .role("Java Dev")
                .appliedDate(LocalDate.now())
                .status(Job.JobStatus.APPLIED)
                .user(testUser)
                .build();
    }

    @Test
    @DisplayName("Should add job successfully")
    void shouldAddJob() {
        JobRequest request = new JobRequest();
        request.setCompany("TCS");
        request.setRole("Java Dev");
        request.setAppliedDate(LocalDate.now());
        request.setStatus(Job.JobStatus.APPLIED);

        when(userRepository.findByEmail("b@test.com"))
                .thenReturn(Optional.of(testUser));
        when(jobRepository.save(any(Job.class)))
                .thenReturn(testJob);

        Job result = jobService.addJob(request, "b@test.com");

        assertNotNull(result);
        assertEquals("TCS", result.getCompany());
        verify(jobRepository, times(1)).save(any(Job.class));
    }

    @Test
    @DisplayName("Should return all jobs for user")
    void shouldReturnAllJobs() {
        when(userRepository.findByEmail("b@test.com"))
                .thenReturn(Optional.of(testUser));
        when(jobRepository.findByUser(testUser))
                .thenReturn(List.of(testJob));

        List<Job> jobs = jobService.getAllJobs("b@test.com");

        assertEquals(1, jobs.size());
        assertEquals("TCS", jobs.get(0).getCompany());
    }

    @Test
    @DisplayName("Should delete job successfully")
    void shouldDeleteJob() {
        when(userRepository.findByEmail("b@test.com"))
                .thenReturn(Optional.of(testUser));
        when(jobRepository.findByIdAndUser(1L, testUser))
                .thenReturn(Optional.of(testJob));

        assertDoesNotThrow(() -> jobService.deleteJob(1L, "b@test.com"));
        verify(jobRepository, times(1)).delete(testJob);
    }

    @Test
    @DisplayName("Should throw exception when job not found")
    void shouldThrowWhenJobNotFound() {
        when(userRepository.findByEmail("b@test.com"))
                .thenReturn(Optional.of(testUser));
        when(jobRepository.findByIdAndUser(99L, testUser))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> jobService.deleteJob(99L, "b@test.com"));
    }

    @Test
    @DisplayName("Should filter jobs by status")
    void shouldFilterByStatus() {
        when(userRepository.findByEmail("b@test.com"))
                .thenReturn(Optional.of(testUser));
        when(jobRepository.findByUserAndStatus(testUser, Job.JobStatus.APPLIED))
                .thenReturn(List.of(testJob));

        List<Job> jobs = jobService.getJobsByStatus("b@test.com", Job.JobStatus.APPLIED);

        assertEquals(1, jobs.size());
        assertEquals(Job.JobStatus.APPLIED, jobs.get(0).getStatus());
    }
}