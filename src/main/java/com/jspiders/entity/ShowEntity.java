package com.jspiders.entity;

import com.jspiders.enums.ShowStatus;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "show")
public class ShowEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "movie_id")
    private MovieEntity movie;

    @ManyToOne
    @JoinColumn(name = "audi_id")
    private AuditoriumEntity auditorium;

    @Column(name = "show_time")
    private LocalDate showTime;
    @Column(name = "end_time")
    private LocalDate endTime;
    @Enumerated(EnumType.STRING)
    private ShowStatus status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalDate showTime) {
        this.showTime = showTime;
    }

    public LocalDate getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDate endTime) {
        this.endTime = endTime;
    }

    public ShowStatus getStatus() {
        return status;
    }

    public MovieEntity getMovie() {
        return movie;
    }

    public void setMovie(MovieEntity movie) {
        this.movie = movie;
    }

    public AuditoriumEntity getAuditorium() {
        return auditorium;
    }

    public void setAuditorium(AuditoriumEntity auditorium) {
        this.auditorium = auditorium;
    }

    public void setStatus(ShowStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ShowEntity{" +
                "id=" + id +
                ", showTime=" + showTime +
                ", endTime=" + endTime +
                ", status=" + status +
                '}';
    }
}
