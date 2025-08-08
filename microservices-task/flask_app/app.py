
from flask import Flask, jsonify
import py_eureka_client.eureka_client as eureka_client
import utils
from flask import request
import tensorflow as tf
import numpy as np
import cv2
import pickle



    





app = Flask(__name__)

# Initialize Eureka client
eureka_client.init(
    eureka_server="http://localhost:8761/eureka/",
    app_name="flask-app",
    instance_port=5000,
)





    

@app.route('/houseSale', methods=['POST'])
def houseSalePred():
    cat_col_final = ['Bsmt Qual', 'Exter Qual', 'Kitchen Qual', 'MS SubClass','Neighborhood', 'Overall Qual']
    num_col_final = ['Garage Area', 'Total Bsmt SF', 'Year Built', 'Year Remod/Add']
    houseSaleDto = request.get_json()


    key_map = {
        "year_built": "Year Built",
        "garage_area": "Garage Area",
        "total_bsmt_sf": "Total Bsmt SF",
        "year_remod_add": "Year Remod/Add",
        "bsmt_qual": "Bsmt Qual",
        "exter_qual": "Exter Qual",
        "kitchen_qual": "Kitchen Qual",
        "ms_subclass": "MS SubClass",
        "neighborhood": "Neighborhood",
        "overall_qual": "Overall Qual"
    }

    houseSaleDtoMod = {}
    for key, val in houseSaleDto.items():
        if key in key_map:
            houseSaleDtoMod[key_map[key]] = val






    for key,val in houseSaleDtoMod.items():
        if (key in cat_col_final):
            with open(f'{key}.sav', 'rb') as file:
                encoder = pickle.load(file)
                encoded_val = encoder.transform([[val]])
                encoded_val = int(encoded_val[0][0])
                houseSaleDtoMod[key] = encoded_val





    
    with open('./minMaxScaler.sav', 'rb') as file:
        scaler = pickle.load(file)

    scaled_val_map = {}
    for feature in scaler.feature_names_in_:
        scaled_val_map[feature] = houseSaleDtoMod[feature]

    scaled_val_arr = scaler.transform([list(scaled_val_map.values())])

    for index, (key, val) in enumerate(scaled_val_map.items()):
        houseSaleDtoMod[key] = scaled_val_arr[0][index]





    with open('./xgb.sav', 'rb') as file:
        model = pickle.load(file)
    prediction = model.predict(np.array(list(houseSaleDtoMod.values())).reshape(1, -1))[0]
    print("---------------------->",prediction)

    return jsonify({'prediction': str(prediction)})

    




if __name__ == '__main__':
    app.run(port=5000,debug=True)



















