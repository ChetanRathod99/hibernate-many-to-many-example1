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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table
public class Club {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int club_id;
	
	@Column
	String club_name;
	
	 @ManyToMany(mappedBy = "club")
	 Set<Students> student = new HashSet();

	public Club(int club_id, String club_name, Set<Students> student) {
		super();
		this.club_id = club_id;
		this.club_name = club_name;
		this.student = student;
	}

	public Club(String club_name, Set<Students> student) {
		super();
		this.club_name = club_name;
		this.student = student;
	}

	public Club(String club_name) {
		super();
		this.club_name = club_name;
	}

	public Club(int club_id, String club_name) {
		super();
		this.club_id = club_id;
		this.club_name = club_name;
	}

	public Club() {
		super();
	}

	public int getClub_id() {
		return club_id;
	}

	public void setClub_id(int club_id) {
		this.club_id = club_id;
	}

	public String getClub_name() {
		return club_name;
	}

	public void setClub_name(String club_name) {
		this.club_name = club_name;
	}

	public Set<Students> getStudent() {
		return student;
	}

	public void setStudent(Set<Students> student) {
		this.student = student;
	}

	@Override
	public String toString() {
		return "Club [club_id=" + club_id + ", club_name=" + club_name + ", student=" + student + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(club_id, club_name, student);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Club other = (Club) obj;
		return club_id == other.club_id && Objects.equals(club_name, other.club_name)
				&& Objects.equals(student, other.student);
	}
	
	
	
	
	

}
