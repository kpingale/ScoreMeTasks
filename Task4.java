public class ReportDAO throws SQLException{
 
    final DataSource dataSource;

    ReportDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }
	
    public List<ReportEntry> fetchMonthlyReport(String accountId,
                                                  int month, int year)
                                                  throws SQLException {
												  
		List<ReportEntry> entries = new ArrayList<>();	

		// FIX: open the connection/resources in the try , this does not requires to be closed explicitely, it will be closed when the scope of try //ends
        try (Connection conn = dataSource.getConnection();
        PreparedStatement ps = conn.prepareStatement(
            "SELECT * FROM report_entries " +
            "WHERE account_id = ? AND MONTH(entry_date) = ? " +
            "AND YEAR(entry_date) = ?"
        )){
        ps.setString(1, accountId);
        ps.setInt(2, month);
        ps.setInt(3, year);
 
		// FIX:
        try(ResultSet rs = ps.executeQuery()){
 
        while (rs.next()) {
            entries.add(mapRow(rs));
        }}}
        return entries;    // conn, ps, rs are never closed
    }
}
