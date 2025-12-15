package com.hit.service;

import com.hit.algorithm.IAlgoCluster;
import com.hit.algorithm.Point2D;
import com.hit.dao.IDao;
import com.hit.dm.Ride;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Service layer for ride sharing application.
 * Contains business logic for managing rides and clustering passengers.
 */
public class RideSharingService {

    private IDao<Ride> rideDao;
    private IAlgoCluster<Point2D> clusterAlgorithm;

    public RideSharingService(IDao<Ride> rideDao, IAlgoCluster<Point2D> clusterAlgorithm) {
        this.rideDao = rideDao;
        this.clusterAlgorithm = clusterAlgorithm;
    }

    /**
     * Adds a new ride.
     */
    public void addRide(Ride ride) throws IOException {
        rideDao.save(ride);
    }

    /**
     * Deletes a ride.
     */
    public void deleteRide(Ride ride) throws IOException {
        rideDao.delete(ride);
    }

    /**
     * Gets a ride by ID.
     */
    public Ride getRide(String id) throws IOException {
        return rideDao.get(id);
    }

    /**
     * Gets all rides.
     */
    public List<Ride> getAllRides() throws IOException {
        return rideDao.getAll();
    }

    /**
     * Clusters pickup locations into groups.
     * Uses the clustering algorithm to group nearby passengers.
     *
     * @param locations List of pickup locations
     * @param numGroups Number of groups to create
     * @return List of clusters
     */
    public List<List<Point2D>> clusterPickupLocations(List<Point2D> locations, int numGroups) {
        return clusterAlgorithm.cluster(locations, numGroups);
    }
}