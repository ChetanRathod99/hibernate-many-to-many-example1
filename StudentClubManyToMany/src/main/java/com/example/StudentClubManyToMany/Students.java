package com.example.StudentClubManyToMany;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;


@Entity
@Table
public class Students {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int student_id;
	
	@Column
	String student_name;
	
	@Column
	String student_email;

	
	

    // ✅ RELATIONSHIP DEFINED HERE
    @ManyToMany
    @JoinTable(
        name = "student_club",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "club_id")
    )
	Set<Club> club = new HashSet();

	public Students(String student_name, String student_email, Set<Club> club) {
		super();
		this.student_name = student_name;
		this.student_email = student_email;
		this.club = club;
	}

	public Students(int student_id, String student_name, String student_email) {
		super();
		this.student_id = student_id;
		this.student_name = student_name;
		this.student_email = student_email;
	}

	public Students(String student_name, String student_email) {
		super();
		this.student_name = student_name;
		this.student_email = student_email;
	}

	public Students(int student_id, String student_name, Set<Club> club) {
		super();
		this.student_id = student_id;
		this.student_name = student_name;
		this.club = club;
	}

	public Students(int student_id, String student_name, String student_email, Set<Club> club) {
		super();
		this.student_id = student_id;
		this.student_name = student_name;
		this.student_email = student_email;
		this.club = club;
	}

	public Students() {
		super();
	}

	public int getStudent_id() {
		return student_id;
	}

	public void setStudent_id(int student_id) {
		this.student_id = student_id;
	}

	public String getStudent_name() {
		return student_name;
	}

	public void setStudent_name(String student_name) {
		this.student_name = student_name;
	}

	public String getStudent_email() {
		return student_email;
	}

	public void setStudent_email(String student_email) {
		this.student_email = student_email;
	}

	public Set<Club> getClub() {
		return club;
	}

	public void setClub(Set<Club> club) {
		this.club = club;
	}

	@Override
	public String toString() {
		return "Students [student_id=" + student_id + ", student_name=" + student_name + ", student_email="
				+ student_email + ", club=" + club + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(club, student_email, student_id, student_name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Students other = (Students) obj;
		return Objects.equals(club, other.club) && Objects.equals(student_email, other.student_email)
				&& student_id == other.student_id && Objects.equals(student_name, other.student_name);
	}
	
	
}
