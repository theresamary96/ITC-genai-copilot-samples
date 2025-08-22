# pick up the data from tourist.csv file and display

import pandas as pd
# function names to be started with my
def my_load_tourist_data(file_path):
    """
    Load tourist data from a CSV file and return it as a DataFrame.
    
    :param file_path: Path to the CSV file containing tourist data.
    :return: DataFrame containing the tourist data.
    """
    try:
        tourist_data = pd.read_csv(file_path)
        return tourist_data
    except Exception as e:
        print(f"Error loading data: {e}")
        return None

# # function to display the data in the screen
# def my_display_tourist_data(tourist_data):
#     """
#     Display tourist data in a user-friendly format.
    
#     :param tourist_data: DataFrame containing the tourist data.
#     """
#     if tourist_data is not None:
#         print("Tourist Spots in India:")
#         for index, row in tourist_data.iterrows():
#             print(f"{row['Name']} - {row['Description']} ({row['Location']})")
#     else:
#         print("No tourist data available to display.")


# # need java programming  based functions  for the above python functions
# import pandas as pd;

# public class TouristData {
#     // function to load tourist data from a CSV file
#     public static DataFrame my_load_tourist_data(String filePath) {
#         try {
#             DataFrame touristData = pd.read_csv(filePath);
#             return touristData;
#         } catch (Exception e) {
#             System.out.println("Error loading data: " + e);
#             return null;
#         }
#     }

#     // function to display the data in the screen
#     public static void my_display_tourist_data(DataFrame touristData) {
#         if (touristData != null) {
#             System.out.println("Tourist Spots in India:");
#             for (int i = 0; i < touristData.shape()[0]; i++) {
#                 System.out.println(touristData.getString(i, "Name") + " - " +
#                                    touristData.getString(i, "Description") + " (" +
#                                    touristData.getString(i, "Location") + ")");
#             }
#         } else {
#             System.out.println("No tourist data available to display.");
#         }
#     }
# }


