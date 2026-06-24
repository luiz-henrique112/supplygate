//package supplygate_backend.repository.service_DB_manipulation;
//
//import supplygate_backend.rules.exceptions.InvalidCredentials;
//import supplygate_backend.models.entities.*;
//import supplygate_backend.repository.ConnectionDB;
//
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//public class ServiceType_data_manipulation {
//	private int company_id = 0;
//
//	private List<ServiceType> executeDBCommand(Action action,
//										 ServiceType serviceType) throws SQLException {
//		List<ServiceType> list = new ArrayList<>();
//
//		try(PreparedStatement stmt = ConnectionDB.connect().prepareStatement(action.getQuery())){
//			switch(action){
//
//				case GET_SERVICE_TYPES -> {
//					stmt.setInt(1, company_id);
//					ResultSet rs = stmt.executeQuery();
//
//					while(rs.next()){
//						int id = rs.getInt("id");
//						int company_id = rs.getInt("company_id");
//						String name = rs.getString("name");
//						String description = rs.getString("description");
//						ServiceType serviceTypes = new ServiceType(id,
//								company_id,
//								name,
//								description);
//						list.add(serviceTypes);
//					}
//				}
//
//				case GET_SERVICE_TYPE -> {
//					// ESSE CASE ESTÁ SUCETÍVEL DE SER APAGADO. REAVALIAR COERÊNCIA DA EXISTÊNCIA DA OPERAÇÃO DESSE CASE
//					stmt.setInt(1, serviceType.get_companyID());
//					stmt.setInt(2, serviceType.getID());
//					ResultSet rs = stmt.executeQuery();
//
//					while(rs.next()){
//						int id = rs.getInt("id");
//						int company_id = rs.getInt("company_id");
//						String name = rs.getString("name");
//						String description = rs.getString("description");
//						ServiceType _serviceType = new ServiceType(id,
//								company_id,
//								name,
//								description);
//						list.add(_serviceType);
//					}
//				}
//
//				case CREATE_SERVICE_TYPE -> {
//					stmt.setInt(2, serviceType.get_companyID());
//					stmt.setString(1, serviceType.get_name());
//					stmt.setString(3, serviceType.get_description());
//					stmt.executeUpdate();
//				}
//				case UPDATE_SERVICE_TYPE -> {
//					stmt.setString(1, serviceType.get_name());
//					stmt.setString(2, serviceType.get_description());
//					stmt.setInt(3, serviceType.getID());
//					stmt.executeUpdate();
//					return null;
//				}
//
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//			return null;
//		}
//		return list;
//	}
//
//
//	public Map<Integer, ServiceType> getServiceTypes(int companyID) throws SQLException {
//		Map<Integer, ServiceType> serviceTypes = new HashMap<>();
//		company_id = companyID;
//		List<ServiceType> list = executeDBCommand(Action.GET_SERVICE_TYPES, null);
//
//		for(ServiceType type : list){
//			serviceTypes.put(type.getID(), type);
//		}
//
//		return serviceTypes;
//	}
//
//	public ServiceType getServiceType(ServiceType _type) throws SQLException {
//		//OLHAR RECADO NO CASE DESSE METODO!!!!!!!
//		//REAVALIAR COERÊNCIA DA EXISTÊNCIA DESSA OPERAÇÃO!!!!!
//		List<ServiceType> type = executeDBCommand(Action.GET_SERVICE_TYPE, _type);
//		ServiceType serviceType = type.get(0);
//		return serviceType;
//	}
//
//	public void createServiceType(ServiceType newServiceType) throws SQLException {
//		executeDBCommand(Action.CREATE_SERVICE_TYPE, newServiceType);
//	}
//
//	public void updateServiceType(ServiceType serviceType) throws SQLException {
//		executeDBCommand(Action.UPDATE_SERVICE_TYPE, serviceType);
//	}
//}
//
//enum Action {
//	GET_SERVICE_TYPES("SELECT * FROM servicetypes WHERE company_id = ?;"),
//	GET_SERVICE_TYPE("SELECT * FROM servicetypes WHERE company_id=? AND id=?;"),
//	CREATE_SERVICE_TYPE("INSERT INTO servicetypes(company_id, name, description) VALUES (?, ?, ?"),
//	UPDATE_SERVICE_TYPE("UPDATE servicetypes SET name=?, description=? WHERE id = ?;");
//
//	private final String query;
//
//	Action(String query) {
//		this.query = query;
//	}
//
//	public String getQuery() {
//		return query;
//	}
//}
